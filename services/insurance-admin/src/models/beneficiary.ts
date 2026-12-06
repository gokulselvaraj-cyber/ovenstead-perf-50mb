export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Beneficiary {
  id: string;
  feeAmount: number;
  term: number;
  approvedBy?: string;
  amount: number;
  productCode: string;
  channel?: string;
  score: number;
  updatedAt: string;
  limitAmount?: number;
  createdAt: string;
  effectiveDate: string;
  currency?: string;
  reasonCode: string;
  dueDate: string;
  region?: string;
  attempts: number;
  accountId: string;
  reference?: string;
  status: string;
  active: boolean;
  riskBand?: string;
  customerId: string;
  expiryDate: string;
  note?: string;
  priority: number;
  branchCode: string;
  externalId?: string;
  ratePercent: number;
}

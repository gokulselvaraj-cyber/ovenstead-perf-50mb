export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Beneficiary {
  id: string;
  note: string;
  approvedBy: string;
  priority?: number;
  region: string;
  score: number;
  feeAmount?: number;
  reasonCode: string;
  currency: string;
  effectiveDate?: string;
  attempts: number;
  ratePercent: number;
  limitAmount?: number;
  externalId: string;
  accountId: string;
  amount?: number;
  expiryDate: string;
  productCode: string;
  reference?: string;
  channel: string;
  riskBand: string;
  term?: number;
  customerId: string;
  createdAt: string;
  active?: boolean;
  dueDate: string;
  status: string;
  updatedAt?: string;
  branchCode: string;
}

export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Valuation {
  id: string;
  ratePercent: number;
  term: number;
  score?: number;
  amount: number;
  feeAmount: number;
  priority?: number;
  approvedBy: string;
  externalId: string;
  limitAmount?: number;
  channel: string;
  currency: string;
  accountId?: string;
  reasonCode: string;
  attempts: number;
  updatedAt?: string;
  createdAt: string;
  status: string;
  region?: string;
  active: boolean;
  branchCode: string;
  reference?: string;
  effectiveDate: string;
  productCode: string;
  note?: string;
  dueDate: string;
  expiryDate: string;
  riskBand?: string;
  customerId: string;
}

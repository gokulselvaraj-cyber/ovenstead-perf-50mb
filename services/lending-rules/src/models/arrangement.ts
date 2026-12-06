export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Arrangement {
  id: string;
  limitAmount: number;
  region: string;
  channel?: string;
  effectiveDate: string;
  productCode: string;
  customerId?: string;
  accountId: string;
  dueDate: string;
  ratePercent?: number;
  term: number;
  reasonCode: string;
  approvedBy?: string;
  updatedAt: string;
  amount: number;
  createdAt?: string;
  note: string;
  currency: string;
  feeAmount?: number;
  score: number;
  riskBand: string;
  externalId?: string;
  reference: string;
  expiryDate: string;
  priority?: number;
  attempts: number;
  branchCode: string;
  active?: boolean;
  status: string;
}

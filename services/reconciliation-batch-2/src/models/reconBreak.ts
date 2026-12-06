export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface ReconBreak {
  id: string;
  score: number;
  effectiveDate: string;
  priority?: number;
  accountId: string;
  note: string;
  attempts?: number;
  customerId: string;
  productCode: string;
  ratePercent?: number;
  reference: string;
  term: number;
  approvedBy?: string;
  createdAt: string;
  limitAmount: number;
  channel?: string;
  status: string;
  dueDate: string;
  active?: boolean;
  currency: string;
  updatedAt: string;
  feeAmount?: number;
  branchCode: string;
  riskBand: string;
  region?: string;
  reasonCode: string;
  amount: number;
  expiryDate?: string;
  externalId: string;
}

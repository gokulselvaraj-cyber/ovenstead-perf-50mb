export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CardAccount {
  id: string;
  customerId: string;
  score: number;
  approvedBy?: string;
  effectiveDate: string;
  accountId: string;
  externalId?: string;
  updatedAt: string;
  currency: string;
  active?: boolean;
  feeAmount: number;
  productCode: string;
  note?: string;
  region: string;
  term: number;
  limitAmount?: number;
  dueDate: string;
  reference: string;
  priority?: number;
  branchCode: string;
  riskBand: string;
  channel?: string;
  ratePercent: number;
  createdAt: string;
  attempts?: number;
  reasonCode: string;
  expiryDate: string;
  status?: string;
  amount: number;
}
